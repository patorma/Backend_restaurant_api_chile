package com.patriciocontreras.restaurat_reservation_api.service;

import com.patriciocontreras.restaurat_reservation_api.domain.entity.Reservation;
import com.patriciocontreras.restaurat_reservation_api.domain.entity.Restaurant;
import com.patriciocontreras.restaurat_reservation_api.domain.entity.User;
import com.patriciocontreras.restaurat_reservation_api.domain.enums.ReservationStatus;
import com.patriciocontreras.restaurat_reservation_api.dto.request.ReservationRequestDTO;
import com.patriciocontreras.restaurat_reservation_api.dto.response.ReservationResponseDTO;
import com.patriciocontreras.restaurat_reservation_api.exception.ResourceNotFoundException;
import com.patriciocontreras.restaurat_reservation_api.mapper.ReservationMapper;
import com.patriciocontreras.restaurat_reservation_api.repository.ReservationRepository;
import com.patriciocontreras.restaurat_reservation_api.repository.RestaurantRepository;
import com.patriciocontreras.restaurat_reservation_api.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@RequiredArgsConstructor
@Service
public class ReservationService {
    // se hace la inyeccion de dependencias mediante el contructor
    private final ReservationRepository reservationRepository;
    //si se hace una reserva es en un restaurante
    // va a ver un momento en el proceso de reserva se necesita recuperar la informacion del restaurante
    //para asociarlo a esa reserva
    //la informacion se va a recuperar de la bd asi que se necesita tener la depenecia
    // de restautantservice
    private final RestaurantRepository restaurantRepository;
   // luego se tiene la dependencia del usuario
    private final UserRepository userRepository;
    //luego viene mapper ya que en los servicios vien un proceso
    //recibe una entidad y se expone un DTO y viceversa
   private final ReservationMapper reservationMapper;

   //recibe la informacion de la reserva
    @Transactional
    public ReservationResponseDTO createReservation
            (ReservationRequestDTO reservationRequestDTO){
        //se recupera informacion del usuario que inicio sesion
        //se debe acceder al contexto de spring security para obtener esa informacion
        Authentication authentication = SecurityContextHolder.getContext()
                                     .getAuthentication(); //del contexto se obtiene la informacion del usuario logeado
        //esa informacion se debe utilizar o parte de ella para recuperar informacion del usuario

       User user = userRepository.findOneByEmail(authentication.getName())
               .orElseThrow(()-> new ResourceNotFoundException("user not found by username"));
        //busco un restaurante con el id que viene en la reserva
        Restaurant restaurant = restaurantRepository.
                 findById(reservationRequestDTO.getRestaurantId())
                  .orElseThrow(()-> new ResourceNotFoundException("restaurant not found by id"));
        // si las validaciones son exitosas ya se crea la reserva
        // si las anteriores búsquedas resultaron bien se realiza la reserva
        // en el mapper tomo la informacion
        Reservation reservation = reservationMapper.toEntity(reservationRequestDTO);
        reservation.setRestaurant(restaurant);
        reservation.setClient(user);
        reservation.setStatus(ReservationStatus.PENDING);
        reservation.calculateTotalAmount(); // calcular monto a pagar
        //reservationRepositor recibe informacion de la entidad
        reservation = reservationRepository.save(reservation);

        return reservationMapper.toResponseDto(reservation);
    }

//buscar las reservas por id delc cliente
// la query lista todas las reservas pero por un cliente en particular
    @Transactional(readOnly = true)
    public List<ReservationResponseDTO> getReservationsByClientId(){

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
         User user = userRepository.findOneByEmail(authentication.getName())
                 .orElseThrow(()->new ResourceNotFoundException("user not found "));
       //user.getId() id del usuario que inicio sesion
         // va a listar toda esa informacion de la reserva que tiene ese usuario
         List<Reservation> reservations = reservationRepository.findByClientId(user.getId());
         return reservationMapper.toResponseDtoList(reservations);

    }

    //recupera la informacion de una reserva por id
// se recupera informacion de una reserva por id
    @Transactional(readOnly = true)
    public ReservationResponseDTO getReservationById(Long reservationId){
        Reservation reservation = reservationRepository.findById(reservationId)
                .orElseThrow(()-> new ResourceNotFoundException("reservation not found"));
        return reservationMapper.toResponseDto(reservation);
    }

    //permite recuperar  o confirmar la reserva , cambia el estado de la reserva
    // de pendiente a pagar
    // se utiliza en un proceso de pago
    //recupero mediante un id los datos de la reserva
    //y cambiarle el estado

    /*
    .orElseThrow(ResourceNotFoundException::new); <=>.orElseThrow(() -> new ResourceNotFoundException());*/

    @Transactional
    public Reservation confirmReservationPayment(Long reservationId){
        Reservation reservation = reservationRepository
                .findById(reservationId)
                .orElseThrow(ResourceNotFoundException::new);
        reservation.setStatus(ReservationStatus.PAID); //paid es pagado

        return reservationRepository.save(reservation);
    }

}

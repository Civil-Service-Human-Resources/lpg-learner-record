package uk.gov.cslearning.record.dto.factory;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import uk.gov.cslearning.record.domain.Booking;
import uk.gov.cslearning.record.dto.BookingDto;

import java.util.Collection;

@Slf4j
@Component
public class BookingDtoFactory {

    public Iterable<BookingDto> createBulk(Collection<Booking> bookings) {
        return bookings.stream().map(this::create).toList();
    }

    public BookingDto create(Booking booking) {
        BookingDto bookingDto = new BookingDto();
        bookingDto.setId(booking.getId());
        bookingDto.setEventUid(booking.getEvent().getUid());
        bookingDto.setLearner(booking.getLearnerUid());
        bookingDto.setBookingTime(booking.getBookingTime());
        bookingDto.setConfirmationTime(booking.getConfirmationTime());
        bookingDto.setCancellationTime(booking.getCancellationTime());
        bookingDto.setPoNumber(booking.getPoNumber());
        bookingDto.setBookingReference(booking.getBookingReference());

        if (booking.getCancellationReason() != null) {
            bookingDto.setCancellationReason(booking.getCancellationReason());
        }

        bookingDto.setStatus(booking.getStatus());
        bookingDto.setAccessibilityOptions(booking.getAccessibilityOptions());

        return bookingDto;
    }
}

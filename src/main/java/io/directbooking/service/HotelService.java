package io.directbooking.service;

import io.directbooking.dto.response.HotelResponse;
import io.directbooking.dto.response.PageResponse;
import io.directbooking.entity.Hotel;
import io.directbooking.exception.CustomException;
import io.directbooking.exception.ErrorCode;
import io.directbooking.repository.HotelRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
public class HotelService {

    private final HotelRepository hotelRepository;

    public HotelService(HotelRepository hotelRepository) {
        this.hotelRepository = hotelRepository;
    }

    @Transactional(readOnly = true)
    public PageResponse<HotelResponse> getAllHotels(Pageable pageable) {
        Page<HotelResponse> page = hotelRepository.findAll(pageable)
                .map(this::convertToResponse);
        return PageResponse.of(page);
    }

    @Transactional(readOnly = true)
    public HotelResponse getHotelById(Long id) {
        Hotel hotel = hotelRepository.findById(id)
                .orElseThrow(() -> new CustomException(ErrorCode.HOTEL_NOT_FOUND));
        return convertToResponse(hotel);
    }

    @Transactional(readOnly = true)
    public PageResponse<HotelResponse> searchHotels(String location, BigDecimal minRating, Pageable pageable) {
        Page<HotelResponse> page = hotelRepository.searchHotels(location, minRating, pageable)
                .map(this::convertToResponse);
        return PageResponse.of(page);
    }

    @Transactional
    public HotelResponse createHotel(Hotel hotel) {
        Hotel savedHotel = hotelRepository.save(hotel);
        return convertToResponse(savedHotel);
    }

    @Transactional
    public HotelResponse updateHotel(Long id, Hotel hotelDetails) {
        Hotel hotel = hotelRepository.findById(id)
                .orElseThrow(() -> new CustomException(ErrorCode.HOTEL_NOT_FOUND));

        hotel.setName(hotelDetails.getName());
        hotel.setDescription(hotelDetails.getDescription());
        hotel.setLocation(hotelDetails.getLocation());
        hotel.setAddress(hotelDetails.getAddress());
        hotel.setLatitude(hotelDetails.getLatitude());
        hotel.setLongitude(hotelDetails.getLongitude());
        hotel.setAmenities(hotelDetails.getAmenities());
        hotel.setImages(hotelDetails.getImages());

        Hotel updatedHotel = hotelRepository.save(hotel);
        return convertToResponse(updatedHotel);
    }

    @Transactional
    public void deleteHotel(Long id) {
        if (!hotelRepository.existsById(id)) {
            throw new CustomException(ErrorCode.HOTEL_NOT_FOUND);
        }
        hotelRepository.deleteById(id);
    }

    private HotelResponse convertToResponse(Hotel hotel) {
        return HotelResponse.builder()
                .id(hotel.getId())
                .name(hotel.getName())
                .description(hotel.getDescription())
                .location(hotel.getLocation())
                .address(hotel.getAddress())
                .latitude(hotel.getLatitude())
                .longitude(hotel.getLongitude())
                .rating(hotel.getRating())
                .reviewCount(hotel.getReviewCount())
                .amenities(hotel.getAmenities())
                .images(hotel.getImages())
                .build();
    }
}

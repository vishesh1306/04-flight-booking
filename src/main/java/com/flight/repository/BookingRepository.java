package com.flight.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.flight.entity.BookingEntity;
@Repository
public interface BookingRepository extends JpaRepository<BookingEntity,String>
{
	Optional<BookingEntity> findByPnrNumber(String pnrNumber);
}

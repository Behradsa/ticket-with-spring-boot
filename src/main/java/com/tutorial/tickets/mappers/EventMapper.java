package com.tutorial.tickets.mappers;

import com.tutorial.tickets.domain.CreateEventRequest;
import com.tutorial.tickets.domain.CreateTicketTypeRequest;
import com.tutorial.tickets.domain.dtos.CreateEventRequestDto;
import com.tutorial.tickets.domain.dtos.CreateEventResponseDto;
import com.tutorial.tickets.domain.dtos.CreateTicketTypeRequestDto;
import com.tutorial.tickets.domain.entities.Event;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface EventMapper {

    CreateTicketTypeRequest fromDto(CreateTicketTypeRequestDto dto);

    CreateEventRequest fromDto(CreateEventRequestDto dto);

    CreateEventResponseDto toDto(Event event);
}

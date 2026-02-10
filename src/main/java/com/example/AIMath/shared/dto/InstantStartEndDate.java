package com.example.AIMath.shared.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
@Builder
public class InstantStartEndDate {
    Instant startDate;
    Instant endDate;
}

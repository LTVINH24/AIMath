package com.example.AIMath.shared.helper;

import com.example.AIMath.shared.dto.InstantStartEndDate;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class DateHelper {
    public InstantStartEndDate convertToInstantStartEndDate(LocalDate startDate, LocalDate endDate){

        if(startDate==null)
        {
            startDate= LocalDate.now().minusDays(30);
        }
        if(endDate==null)
        {
            endDate= LocalDate.now();
        }
        return InstantStartEndDate.builder()
                .startDate(startDate.atStartOfDay(ZoneId.systemDefault()).toInstant())
                .endDate(endDate.atTime(LocalTime.MAX).atZone(ZoneId.systemDefault()).toInstant())
                .build();

    }
}

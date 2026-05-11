package com.portal.api.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonInclude
public class CarPostDTO {
    private String model;

    private String brand;

    private String description;

    private String engineVersion;

    private String city;

    private String createDate;

    private Long ownerId;

    private String ownerName;

    private String onwerType;

    private String contact;
}

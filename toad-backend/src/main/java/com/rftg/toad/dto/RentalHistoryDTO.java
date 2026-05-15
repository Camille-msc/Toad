package com.rftg.toad.dto;

import java.time.LocalDateTime;

public class RentalHistoryDTO {

    private Integer rentalId;
    private Integer customerId;
    private LocalDateTime rentalDate;
    private LocalDateTime returnDate;
    private String filmTitle;
    private Integer inventoryId;
    private Integer statusId;

    public RentalHistoryDTO(Integer rentalId, Integer customerId, LocalDateTime rentalDate,
                            LocalDateTime returnDate, String filmTitle, Integer inventoryId,
                            Integer statusId) {
        this.rentalId = rentalId;
        this.customerId = customerId;
        this.rentalDate = rentalDate;
        this.returnDate = returnDate;
        this.filmTitle = filmTitle;
        this.inventoryId = inventoryId;
        this.statusId = statusId;
    }

    public Integer getRentalId() { return rentalId; }
    public Integer getCustomerId() { return customerId; }
    public LocalDateTime getRentalDate() { return rentalDate; }
    public LocalDateTime getReturnDate() { return returnDate; }
    public String getFilmTitle() { return filmTitle; }
    public Integer getInventoryId() { return inventoryId; }
    public Integer getStatusId() { return statusId; }
}

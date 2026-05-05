package com.re.bai05.dto;

import com.re.bai05.validator.ValidTourCode;
import com.re.bai05.validator.ValidTourDate;
import com.re.bai05.validator.ValidTourPrice;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.time.LocalDate;

@ValidTourPrice
@ValidTourDate
public class TourDto {

    @NotBlank(message = "Mã tour không được để trống")
    @ValidTourCode
    private String tourCode;

    @NotBlank(message = "Tên tour không được để trống")
    private String tourName;

    @NotNull(message = "Giá người lớn không được để trống")
    @Positive(message = "Giá người lớn phải lớn hơn 0")
    private BigDecimal adultPrice;

    @NotNull(message = "Giá trẻ em không được để trống")
    @Positive(message = "Giá trẻ em phải lớn hơn 0")
    private BigDecimal childPrice;

    @NotNull(message = "Ngày khởi hành không được để trống")
    @FutureOrPresent(message = "Ngày khởi hành phải từ hôm nay trở đi")
    private LocalDate startDate;

    @NotNull(message = "Ngày kết thúc không được để trống")
    private LocalDate endDate;

    public TourDto() {
    }

    public String getTourCode() {
        return tourCode;
    }

    public void setTourCode(String tourCode) {
        this.tourCode = tourCode;
    }

    public String getTourName() {
        return tourName;
    }

    public void setTourName(String tourName) {
        this.tourName = tourName;
    }

    public BigDecimal getAdultPrice() {
        return adultPrice;
    }

    public void setAdultPrice(BigDecimal adultPrice) {
        this.adultPrice = adultPrice;
    }

    public BigDecimal getChildPrice() {
        return childPrice;
    }

    public void setChildPrice(BigDecimal childPrice) {
        this.childPrice = childPrice;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }
}
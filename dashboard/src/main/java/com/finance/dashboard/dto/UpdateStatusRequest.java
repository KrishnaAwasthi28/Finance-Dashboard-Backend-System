package com.finance.dashboard.dto;

import com.finance.dashboard.model.Status;
import lombok.Data;

@Data
public class UpdateStatusRequest {
    private Status status;
}

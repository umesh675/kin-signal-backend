package com.kinsingle.model;

import java.time.LocalDateTime;
import java.util.Map;

public record ErrorResponse(LocalDateTime timeStamp, String msg, int status,
                            Map<String,String> errorFields){
}

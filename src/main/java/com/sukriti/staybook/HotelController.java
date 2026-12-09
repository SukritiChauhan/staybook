package com.sukriti.staybook;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HotelController {
     private final HotelService hotelService;
     public HotelController (HotelService hotelService){
         this.hotelService= hotelService;
     }
     @GetMapping("/hello")
    public String hello(){
         return hotelService.hello();
     }


}

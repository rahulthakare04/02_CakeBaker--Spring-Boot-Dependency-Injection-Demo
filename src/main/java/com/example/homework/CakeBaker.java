package com.example.homework;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class CakeBaker {
    Frosting frosting;
    Syrup syrup;

    @Autowired
    public CakeBaker(@Qualifier("chocolateFrosting") Frosting frosting,@Qualifier("strawberrySyrup") Syrup syrup){
        this.frosting=frosting;
        this.syrup=syrup;
    }

    public void bakeCake(){
        System.out.println("🍰 Cake Baking Started");
        System.out.println(frosting.getFrostingType());
        System.out.println(syrup.getSyrupType());

    }
}

package com.example.strategy;

import com.example.OceanMap;
import com.example.Ship;


public interface PirateMovementStrategy {
   
    int[] computeNextMove(int pirateX, int pirateY, Ship ship, OceanMap map);

    String getName();
}

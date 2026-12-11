package com.zipster.hytalemmo.playerclasses;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class ClassManager {

    private final Map<UUID, PlayerClass> classMap;

    public ClassManager(){
        classMap = new HashMap<>();
    }

    public void setClass(UUID playerID, PlayerClass playerClass){
        classMap.put(playerID, playerClass);
     }

    public PlayerClass getClass(UUID playerID){
        return classMap.getOrDefault(playerID, PlayerClass.NONE);
    }

    public void clearClass(UUID playerID){
        setClass(playerID, PlayerClass.NONE);
    }
}



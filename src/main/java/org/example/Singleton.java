package org.example;

import java.io.Serializable;

public final class Singleton implements Serializable, Cloneable {

    private volatile static Singleton INSTANCE;

    private Singleton() {
        if (INSTANCE != null) {
            throw new RuntimeException("Cannot instantiate Singleton class more than once");
        }
    }

    public static Singleton getInstance(){
        if (INSTANCE == null){
            synchronized (Singleton.class){
                if (INSTANCE == null){
                    INSTANCE = new Singleton();
                }
            }
        }
        return INSTANCE;
    }

/*    @Override
    public Singleton clone() { // CloneNotSupportedException

    }

    //Override readResolve function - SerializationException

    */
}

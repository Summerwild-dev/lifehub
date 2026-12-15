package com.lifehub.utils;

public interface ILock {

    boolean trylock(long timeoutsec);

    void unlock();
}

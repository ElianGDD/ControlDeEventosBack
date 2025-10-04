package com.RisosuIT.EDesalesPrueba3SeptiembreBACKEND.JPA;

import java.util.List;


public class Result<T> {
    public boolean correct;
    public String errorMessage;
    public T object;
    public List<T> objects;
    public Exception ex;

}

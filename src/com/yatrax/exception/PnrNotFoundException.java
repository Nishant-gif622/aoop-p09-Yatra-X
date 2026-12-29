package com.yatrax.exception;

public class PnrNotFoundException extends Exception {
    public PnrNotFoundException(String pnr) {
         super("No booking found for PNR: " + pnr);
    }

}

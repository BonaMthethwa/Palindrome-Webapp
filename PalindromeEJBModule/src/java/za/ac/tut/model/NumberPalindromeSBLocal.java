/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package za.ac.tut.model;

import javax.ejb.Local;

/**
 *
 * @author User
 */
@Local
public interface NumberPalindromeSBLocal {

    boolean isValid(Integer number) throws NumbersException;

    boolean isPalindrome(Integer number);

    int reversedNumber(Integer number);
    
}

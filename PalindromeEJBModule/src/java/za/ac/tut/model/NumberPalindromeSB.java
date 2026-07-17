/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package za.ac.tut.model;

import javax.ejb.Stateless;

/**
 *
 * @author User
 */
@Stateless
public class NumberPalindromeSB implements NumberPalindromeSBLocal {

    

    @Override
    public boolean isPalindrome(Integer number) {
        boolean isNumPalindrome=false;
        if(isThisNumberPalindrome(number)){
            isNumPalindrome=true;
        }
        return isNumPalindrome;
    }

    @Override
    public int reversedNumber(Integer number) {
         int reversedNum, firstNum, secNum, thirdNum, rem;
        
        firstNum=number/100;
        rem=number%100;
        secNum=rem/10;
        thirdNum=rem%10;
        
        reversedNum=thirdNum*100+ secNum*10+ firstNum;
        return reversedNum;
    }

    private boolean isThisNumberPalindrome(int number){
        boolean isPalindrome=false;
        int reversedNum, firstNum, secNum, thirdNum, rem;
        
        firstNum=number/100;
        rem=number%100;
        secNum=rem/10;
        thirdNum=rem%10;
        
        reversedNum=thirdNum*100+ secNum*10+ firstNum;
        
        if(reversedNum==number){
            isPalindrome=true;
        }
        return isPalindrome;
        
    }

    @Override
    public boolean isValid(Integer number) throws NumbersException {
        int remainder=number/100;
        if(remainder>0 && remainder<10){
            boolean isNumberValid=true;
            return isNumberValid;
        }else{
            throw new NumbersException(number + " is not valid ");
        }
    }
}

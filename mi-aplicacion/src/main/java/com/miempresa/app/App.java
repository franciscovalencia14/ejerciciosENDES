package com.miempresa.app;

import com.github.javafaker.Faker;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
    	Faker fake=new Faker();
        System.out.println( fake.pokemon().name() );
    }
}

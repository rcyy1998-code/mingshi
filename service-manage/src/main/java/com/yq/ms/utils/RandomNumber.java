package com.yq.ms.utils;

import java.util.Random;

public class RandomNumber {


	public static long getRandom(){
		Random random =  new Random();
		long num = random.nextLong();
		long twoRandom =  Math.abs(num % 10000000000000L);
		return twoRandom;
	}
}

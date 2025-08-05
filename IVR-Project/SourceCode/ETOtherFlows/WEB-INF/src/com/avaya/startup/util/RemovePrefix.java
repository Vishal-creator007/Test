package com.avaya.startup.util;

public class RemovePrefix {
	
	
	public static String removePrefix(String str, String prefix) {
        if (str.startsWith(prefix)) {
            return str.substring(prefix.length());
        }
        return str;
    }
}

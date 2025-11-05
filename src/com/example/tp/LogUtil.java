package com.example.tp;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class LogUtil {

	public static void logError(String message) {
		try (FileWriter fw = new FileWriter("error.log", true); PrintWriter pw = new PrintWriter(fw)) {
			pw.println(message);
		} catch (IOException e) {

			System.err.println("Impossible d'écrire dans error.log : " + e.getMessage());
		}
	}

}

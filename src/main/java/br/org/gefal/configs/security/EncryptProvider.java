package br.org.gefal.configs.security;

import io.quarkus.elytron.security.common.BcryptUtil;

public class EncryptProvider {
	
	private EncryptProvider() {}

	
	public static String encryptPassword(String password) {
		return BcryptUtil.bcryptHash(password);
	}
	
	public static boolean matchPassword(String password, String hashPassword) {
		return BcryptUtil.matches(password, hashPassword);
	}
}

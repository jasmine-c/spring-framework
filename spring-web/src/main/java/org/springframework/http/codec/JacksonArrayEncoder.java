package org.springframework.http.codec;

public interface JacksonArrayEncoder {
	byte[] getDelimiter();

	byte[] getPrefix();

	byte[] getSuffix();
}

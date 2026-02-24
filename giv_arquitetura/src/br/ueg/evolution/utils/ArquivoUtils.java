package br.ueg.evolution.utils;

import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;

import org.apache.commons.codec.binary.Base64;

public class ArquivoUtils {

	public static String getRoot(){
		return File.listRoots()[0].getAbsolutePath();
	}

	public static boolean existaArquivo(String path) {
		return new File(path).exists();
	}
	
	public static void  copiarArquivo(String image_base64, String pathNewFile) throws Exception {
		String[] folders = pathNewFile.replace(File.separator, ";").substring(0, pathNewFile.lastIndexOf(File.separator)).split(";");

		if( ! ObjectUtils.isNullOrEmpty(folders)) {
			String new_folder = "";

			for (String string : folders) {

				new_folder = new_folder + File.separator + string;
				File file = new File(new_folder);
				
				if( ! file.exists()) {	
					file.mkdirs();
				}
			}
		}
		
		File file = new File(pathNewFile);
		byte dear[] = new Base64().decode(image_base64); // org.apache.commons.codec.binary.Base64.decodeBase64(image_base64);

		OutputStream stream = new FileOutputStream(file);
		stream.write(dear);
		stream.close();		
		
		System.out.println("Escreveu");
	}
}

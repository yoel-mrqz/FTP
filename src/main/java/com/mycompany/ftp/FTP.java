package com.mycompany.ftp;

import org.apache.commons.net.ftp.*;
import org.apache.commons.net.ftp.FTPClient;
import org.apache.commons.net.ftp.FTPFile;

import java.io.FileOutputStream;
import java.io.FileInputStream;
import java.io.IOException;

public class FTP {

    public static void main(String[] args) {
        FTPClient ftpClient = new FTPClient();

        String server = "eu-central-1.sftpcloud.io";  // Cambiar al servidor FTP
        int port = 21;                      // Puerto del servidor FTP (por defecto es 21)
        String user = "ef1f1a65140444ddaa3157c990707771";            // Cambiar al usuario FTP
        String pass = "mLYeDsR5R5moPRIVIPRn8yH0UlxYEACw";         // Cambiar a la contraseña FTP

        try {
            // Conectar al servidor FTP
            ftpClient.connect(server, port);
            boolean login = ftpClient.login(user, pass);

            if (login) {
                System.out.println("Conectado al servidor FTP");

                FTPFile[] files = ftpClient.listFiles();

                System.out.println("Archivos y directorios en el directorio raiz: ");
                for (FTPFile file : files) {
                    if (file.isFile()) {
                        System.out.println("[Archivo] " + file.getName() + " (Tamaño: " + file.getSize() + " bytes)");
                    } else if (file.isDirectory()) {
                        System.out.println("[Directorio] " + file.getName());
                    } else {
                        System.out.println("[Desconocido] " + file.getName());
                    }
                }

                // Subir un archivo al servidor
                String localFile = "archivo_local.txt";
                FileInputStream fis = new FileInputStream(localFile);
                boolean uploadSuccess
                        = ftpClient.storeFile(
                                "/remoto_subido.txt",
                                fis);
                fis.close();

                if (uploadSuccess) {
                    System.out.println("Archivo subido con éxito");
                }

                ftpClient.changeWorkingDirectory("/directorio1");

                // Listar archivos en el directorio actual
                files = ftpClient.listFiles();

                System.out.println("Archivos y directorios en el directorio raiz: ");
                for (FTPFile file : files) {
                    if (file.isFile()) {
                        System.out.println("[Archivo] " + file.getName() + " (Tamaño: " + file.getSize() + " bytes)");
                    } else if (file.isDirectory()) {
                        System.out.println("[Directorio] " + file.getName());
                    } else {
                        System.out.println("[Desconocido] " + file.getName());
                    }
                }

                System.out.println("Procedo a descargar y enviar");
                // Cambiar al modo de transferencia binario (para archivos no textuales)
                //ftpClient.setFileType(FTP.BINARY_FILE_TYPE);

                // Descargar un archivo desde el servidor
                String remoteFile = "/remoto.txt";
                FileOutputStream fos = new FileOutputStream("remoto_descargado.txt");
                boolean success = ftpClient.retrieveFile(remoteFile, fos);
                fos.close();

                if (success) {
                    System.out.println("Archivo descargado con éxito");
                }
                ftpClient.changeWorkingDirectory("/");

                // Subir un archivo al servidor
                String localFile2 = "remoto_descargado.txt";
                FileInputStream fis2 = new FileInputStream(localFile2);
                boolean uploadSuccess2
                        = ftpClient.storeFile(
                                "/remoto_subido2.txt",
                                fis2);
                fis2.close();

                if (uploadSuccess2) {
                    System.out.println("Archivo subido con éxito");
                }

                // Listar archivos en el directorio actual
                String[] files2 = ftpClient.listNames();
                System.out.println("Archivos en el servidor:");
                for (String file : files2) {
                    System.out.println("- " + file);
                }
                // Cerrar sesión
                ftpClient.logout();
            } else {
                System.out.println("No se pudo conectar al servidor FTP. Verifica usuario y contraseña.");
            }

        } catch (IOException ex) {
            ex.printStackTrace();
        } finally {
            try {
                if (ftpClient.isConnected()) {
                    ftpClient.disconnect();
                }
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        }
    }
}

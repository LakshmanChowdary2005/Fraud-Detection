
package com.example.frauddetection.controller;

import com.google.zxing.BarcodeFormat;

import com.google.zxing.common.BitMatrix;

import com.google.zxing.qrcode.QRCodeWriter;

import org.springframework.http.MediaType;

import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.bind.annotation.RequestParam;

import org.springframework.web.bind.annotation.RestController;

import javax.imageio.ImageIO;

import java.awt.image.BufferedImage;

import java.io.ByteArrayOutputStream;

@RestController
public class QrController {

    @GetMapping(

            value = "/qr/generate",

            produces = MediaType.IMAGE_PNG_VALUE
    )

    public byte[] generateQr(

            @RequestParam String text

    ) throws Exception {

        // QR WRITER

        QRCodeWriter qrCodeWriter =
                new QRCodeWriter();

        // CREATE MATRIX

        BitMatrix bitMatrix =

                qrCodeWriter.encode(

                        text,

                        BarcodeFormat.QR_CODE,

                        300,

                        300
                );

        // IMAGE

        BufferedImage image =
                new BufferedImage(

                        300,

                        300,

                        BufferedImage.TYPE_INT_RGB
                );

        // GENERATE PIXELS

        for(

                int x = 0;

                x < 300;

                x++
        ){

            for(

                    int y = 0;

                    y < 300;

                    y++
            ){

                image.setRGB(

                        x,

                        y,

                        bitMatrix.get(x, y)

                                ?

                                0x000000

                                :

                                0xFFFFFF
                );
            }
        }

        // OUTPUT STREAM

        ByteArrayOutputStream output =
                new ByteArrayOutputStream();

        ImageIO.write(

                image,

                "PNG",

                output
        );

        return output.toByteArray();
    }
}
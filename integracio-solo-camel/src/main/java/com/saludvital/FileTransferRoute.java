package com.saludvital;

import org.apache.camel.builder.RouteBuilder;
import org.apache.camel.main.Main;

public class FileTransferRoute extends RouteBuilder {

    public static void main(String[] args) throws Exception {
        Main main = new Main();
        main.configure().addRoutesBuilder(new FileTransferRoute());
        main.run();
    }

    @Override
    public void configure() {

        from("file:input?delete=false&readLock=changed")
                .routeId("file-route")
                .log("Procesando archivo: ${file:name}")
                .convertBodyTo(String.class)
                .process(exchange -> {
                    String body = exchange.getIn().getBody(String.class);
                    exchange.getIn().setBody(body.toUpperCase());
                })
                .to("file:output?fileName=${file:name}")
                .log("Archivo ${file:name} procesado en ${date:now:yyyy-MM-dd HH:mm:ss}");
    }

}

package Rutas;
import org.apache.camel.Exchange;
import org.apache.camel.builder.RouteBuilder;

public class RutaInicial extends RouteBuilder {

    @Override
    public void configure() throws Exception {

        from("direct:ejemploConsumoExterno")
                .log("Peticion de entrada: ${body}")
                .setHeader(Exchange.HTTP_METHOD, constant("POST"))
                .setHeader(Exchange.CONTENT_TYPE, constant("application/json"))
                .to("http://localhost:8080//ejemplo?bridgeEndpoint=true")
                .log("Respuesta Api externa: ${body}")
                .end();

    }
}


package com.company.websocket.config;
import com.company.websocket.handlers.SocketConnectionHandler;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.socket.config.annotation.EnableWebSocket;
import org.springframework.web.socket.config.annotation.WebSocketConfigurer;
import org.springframework.web.socket.config.annotation.WebSocketHandlerRegistry;



//se gestiona las conexiones del socket web por esta clase, es como la central de telefono
@Configuration
@EnableWebSocket
public class WebSocketConfig implements WebSocketConfigurer {

	//anular un metodo que registra el socket , manejadores de un registro
    @Override
    public void registerWebSocketHandlers(WebSocketHandlerRegistry registry) {

        registry
            .addHandler(new SocketConnectionHandler(), "/hello")
            .setAllowedOrigins("*");
    }
}

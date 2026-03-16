package br.com.ezequielAmorim;

import java.lang.annotation.*;

@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)

public @interface TabelaAnotation {

   String[] nomeDaTabela();

}

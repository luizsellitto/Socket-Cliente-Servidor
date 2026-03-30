package org.example.annotations;

import java.lang.annotation.*;

@Retention(RetentionPolicy.RUNTIME) //->Só funciona no tempo de execução
@Target(ElementType.TYPE) //->pega classe

public @interface MiniController {
    String value();
}
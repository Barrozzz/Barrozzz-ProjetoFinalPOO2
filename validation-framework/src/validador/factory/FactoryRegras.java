package validador.factory;

import validador.regras.RegraValidacao;

public interface FactoryRegras {

        RegraValidacao<?> criar(Class<? extends RegraValidacao<?>> classeRegra);
}
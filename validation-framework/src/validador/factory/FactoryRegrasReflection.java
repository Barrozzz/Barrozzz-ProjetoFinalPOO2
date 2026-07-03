package validador.factory;

import java.util.HashMap;
import java.util.Map;

import validador.regras.RegraValidacao;

public class FactoryRegrasReflection implements FactoryRegras {

    private final Map<Class<? extends RegraValidacao<?>>, RegraValidacao<?>> regrasCriadas = new HashMap<>();

    @Override
    public RegraValidacao<?> criar(Class<? extends RegraValidacao<?>> classeRegra) {
        return regrasCriadas.computeIfAbsent(classeRegra, this::instanciar);
    }

    private RegraValidacao<?> instanciar(Class<? extends RegraValidacao<?>> classeRegra) {
        try {
            return classeRegra.getDeclaredConstructor().newInstance();
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException("Erro ao criar regra: " + classeRegra.getName(), e);
        }
    }
}
package xyz.chemthunder.arboreal.api.util.objects;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

/**
 * @author Chemthunder
 */
@SuppressWarnings("unused")
public class GenericListBuilder<T> {
    protected final List<T> elements;

    public GenericListBuilder() {
        this.elements = new ArrayList<>();
    }

    public GenericListBuilder(List<T> initializer) {
        this.elements = initializer;
    }

    public static <T> GenericListBuilder<T> create() {
        return new GenericListBuilder<>();
    }

    public <M extends T> GenericListBuilder<T> add(M object) {
        this.elements.add(object);
        return this;
    }

    public <M extends T> GenericListBuilder<T> add(Supplier<M> object) {
        this.elements.add(object.get());
        return this;
    }

    public List<T> build() {
        return this.elements;
    }
}

package org.example;

import java.util.ArrayList;

public class WorkintechList extends ArrayList<Object> {

    @Override
    public boolean add(Object element) {
        if (this.contains(element)) {
            return false;
        }

        return super.add(element);
    }

    public void sort() {
        super.sort((first, second) -> {

            if (first instanceof String && second instanceof String) {
                return ((String) first).compareTo((String) second);
            }

            if (first instanceof Number && second instanceof Number) {
                return Double.compare(
                        ((Number) first).doubleValue(),
                        ((Number) second).doubleValue()
                );
            }

            return first.getClass().getSimpleName()
                    .compareTo(second.getClass().getSimpleName());
        });
    }

    @Override
    public boolean remove(Object element) {
        boolean isRemoved = super.remove(element);

        this.sort();

        return isRemoved;
    }
}

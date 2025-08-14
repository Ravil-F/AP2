package animal;
import animal.BaseIterator;
import java.util.List;

public class AnimalIterator implements BaseIterator {
    private List<Animal> animals;
    private Integer indCurrent;

    public AnimalIterator (List<Animal> animals){
        this.animals = animals;
        this.indCurrent = 0;
    }

    @Override
    public Animal next() {
        Animal tmp = animals.get(indCurrent);
        ++this.indCurrent;
        return tmp;
    }

    @Override
    public boolean hasNext() {
        return animals.size() > indCurrent;
    }

    @Override
    public void reset() {
        indCurrent = 0;
    }
}

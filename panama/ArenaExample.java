import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import java.lang.foreign.MemoryLayout;
import java.lang.foreign.ValueLayout;
import java.lang.foreign.MemoryLayout.PathElement;

public class ArenaExample {
    public static void main(String[] args) {
        // try (Arena arena = Arena.ofConfined()) {
        //     MemorySegment segment = arena.allocate(ValueLayout.JAVA_INT);
        //     segment.set(ValueLayout.JAVA_INT, 0, 2343468);
        //     segment.set(ValueLayout.JAVA_INT, 1, 98);
        //     System.out.println(segment.get(ValueLayout.JAVA_INT , 0));
        // }

        //like one would define a struct in c 
        MemoryLayout layout = MemoryLayout.structLayout(
            ValueLayout.JAVA_INT.withName("id"),
            ValueLayout.JAVA_INT.withName("value")
        );

        try(Arena arena = Arena.ofConfined()){

            //allocating memory to the layout
            MemorySegment segment = arena.allocate(layout);    
            
            segment.set(ValueLayout.JAVA_INT , layout.byteOffset(PathElement.groupElement("id")) , 23);
            segment.set(ValueLayout.JAVA_INT , layout.byteOffset(PathElement.groupElement("value")) , 69);
            
            int id = segment.get(ValueLayout.JAVA_INT , layout.byteOffset(PathElement.groupElement("id")));
            int value = segment.get(ValueLayout.JAVA_INT , layout.byteOffset(PathElement.groupElement("value")));

            System.out.println("ID = " + id + " , value = " + value);
        }
    }
}

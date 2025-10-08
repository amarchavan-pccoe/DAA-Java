class CustomerOrder {
    long time;
    String id;

    public CustomerOrder(long time, String id) {
        this.time = time;
        this.id = id;
    }

    @Override
    public String toString() {
        return "Order ID: " + id + " | Timestamp: " + time;
    }
}

class OrderSorter {
    public static void mergeSort(CustomerOrder[] data, int first, int last) {
        if (first < last) {
            int middle = (first + last) / 2;
            mergeSort(data, first, middle);
            mergeSort(data, middle + 1, last);
            merge(data, first, middle, last);
        }
    }

    private static void merge(CustomerOrder[] data, int first, int middle, int last) {
        int leftSize = middle - first + 1;
        int rightSize = last - middle;

        CustomerOrder[] left = new CustomerOrder[leftSize];
        CustomerOrder[] right = new CustomerOrder[rightSize];

        for (int i = 0; i < leftSize; i++)
            left[i] = data[first + i];
        for (int j = 0; j < rightSize; j++)
            right[j] = data[middle + 1 + j];

        int i = 0, j = 0, k = first;

        while (i < leftSize && j < rightSize) {
            if (left[i].time <= right[j].time)
                data[k++] = left[i++];
            else
                data[k++] = right[j++];
        }

        while (i < leftSize)
            data[k++] = left[i++];
        while (j < rightSize)
            data[k++] = right[j++];
    }

    public static void display(CustomerOrder[] data) {
        for (CustomerOrder item : data)
            System.out.println(item);
    }
}

public class CustomerOrderSorting {
    public static void main(String[] args) {
        CustomerOrder[] orders = {
            new CustomerOrder(1633036800000L, "ORD001"),
            new CustomerOrder(1633123200000L, "ORD002"),
            new CustomerOrder(1633209600000L, "ORD003"),
            new CustomerOrder(1632950400000L, "ORD004")
        };

        
        System.out.println("Dta before Sorting:");
        OrderSorter.display(orders);System.out.println("\n\n\n\n");
        
        OrderSorter.mergeSort(orders, 0, orders.length - 1);
        System.out.println("Orders sorted by timestamp:");
        OrderSorter.display(orders);
    }
}

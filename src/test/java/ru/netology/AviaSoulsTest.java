package ru.netology;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.Comparator;


class AviaSoulsTest {

    @Test
    public void testSortFewTickets() {
        AviaSouls manager = new AviaSouls();
        Ticket ticket1 = new Ticket("MSK", "RND", 5000, 11, 13);
        Ticket ticket2 = new Ticket("MSK", "RND", 6000, 15, 17);
        Ticket ticket3 = new Ticket("MSK", "RND", 17000, 10, 12);
        Ticket ticket4 = new Ticket("MSK", "RND", 2000, 14, 16);
        Ticket ticket5 = new Ticket("SPB", "RND", 3000, 9, 11);
        Ticket ticket6 = new Ticket("RND", "NSK", 15000, 11, 15);
        Ticket ticket7 = new Ticket("MSK", "RND", 10000, 20, 23);
        Ticket ticket8 = new Ticket("SPB", "MSK", 2000, 8, 10);
        manager.add(ticket1);
        manager.add(ticket2);
        manager.add(ticket3);
        manager.add(ticket4);
        manager.add(ticket5);
        manager.add(ticket6);
        manager.add(ticket7);
        manager.add(ticket8);

        Ticket[] actual = manager.search("MSK", "RND");
        Ticket[] expected = {ticket4, ticket1, ticket2, ticket7, ticket3};

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void testSortZeroTickets() {
        AviaSouls manager = new AviaSouls();
        Ticket ticket1 = new Ticket("MSK", "RND", 5000, 11, 13);
        Ticket ticket2 = new Ticket("MSK", "RND", 6000, 15, 17);
        Ticket ticket3 = new Ticket("MSK", "RND", 17000, 10, 12);
        Ticket ticket4 = new Ticket("MSK", "RND", 2000, 14, 16);
        Ticket ticket5 = new Ticket("SPB", "RND", 3000, 9, 11);
        Ticket ticket6 = new Ticket("RND", "NSK", 15000, 11, 15);
        Ticket ticket7 = new Ticket("MSK", "RND", 10000, 20, 23);
        Ticket ticket8 = new Ticket("SPB", "MSK", 2000, 8, 10);
        manager.add(ticket1);
        manager.add(ticket2);
        manager.add(ticket3);
        manager.add(ticket4);
        manager.add(ticket5);
        manager.add(ticket6);
        manager.add(ticket7);
        manager.add(ticket8);

        Ticket[] actual = manager.search("MSK", "ND");
        Ticket[] expected = {};

        Assertions.assertArrayEquals(expected, actual);
    }
    @Test
    public void testSortOneTickets() {
        AviaSouls manager = new AviaSouls();
        Ticket ticket1 = new Ticket("MSK", "RND", 5000, 11, 13);
        Ticket ticket2 = new Ticket("MSK", "RND", 6000, 15, 17);
        Ticket ticket3 = new Ticket("MSK", "RND", 17000, 10, 12);
        Ticket ticket4 = new Ticket("MSK", "RND", 2000, 14, 16);
        Ticket ticket5 = new Ticket("SPB", "RND", 3000, 9, 11);
        Ticket ticket6 = new Ticket("RND", "NSK", 15000, 11, 15);
        Ticket ticket7 = new Ticket("MSK", "RND", 10000, 20, 23);
        Ticket ticket8 = new Ticket("SPB", "MSK", 2000, 8, 10);
        manager.add(ticket1);
        manager.add(ticket2);
        manager.add(ticket3);
        manager.add(ticket4);
        manager.add(ticket5);
        manager.add(ticket6);
        manager.add(ticket7);
        manager.add(ticket8);

        Ticket[] actual = manager.search("SPB", "MSK");
        Ticket[] expected = {ticket8};

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void testSortFewTicketsNew() {
        AviaSouls manager = new AviaSouls();
        Ticket ticket1 = new Ticket("MSK", "RND", 5000, 11, 12);//1
        Ticket ticket2 = new Ticket("MSK", "RND", 6000, 15, 17);//2
        Ticket ticket3 = new Ticket("MSK", "RND", 17000, 10, 12);//2
        Ticket ticket4 = new Ticket("MSK", "RND", 2000, 14, 18); //4
        Ticket ticket5 = new Ticket("SPB", "RND", 3000, 9, 11);
        Ticket ticket6 = new Ticket("RND", "NSK", 15000, 11, 15);
        Ticket ticket7 = new Ticket("MSK", "RND", 10000, 20, 23);//3
        Ticket ticket8 = new Ticket("SPB", "MSK", 2000, 8, 10);
        manager.add(ticket1);
        manager.add(ticket2);
        manager.add(ticket3);
        manager.add(ticket4);
        manager.add(ticket5);
        manager.add(ticket6);
        manager.add(ticket7);
        manager.add(ticket8);
        Comparator<Ticket> comparator = new TicketTimeComparator();

        Ticket[] actual = manager.searchAndSortBy("MSK", "RND", comparator);
        Ticket[] expected = {ticket1, ticket2, ticket3, ticket7, ticket4};

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void testSortZeroTicketsNew() {
        AviaSouls manager = new AviaSouls();
        Ticket ticket1 = new Ticket("MSK", "RND", 5000, 11, 13);
        Ticket ticket2 = new Ticket("MSK", "RND", 6000, 15, 17);
        Ticket ticket3 = new Ticket("MSK", "RND", 17000, 10, 12);
        Ticket ticket4 = new Ticket("MSK", "RND", 2000, 14, 16);
        Ticket ticket5 = new Ticket("SPB", "RND", 3000, 9, 11);
        Ticket ticket6 = new Ticket("RND", "NSK", 15000, 11, 15);
        Ticket ticket7 = new Ticket("MSK", "RND", 10000, 20, 23);
        Ticket ticket8 = new Ticket("SPB", "MSK", 2000, 8, 10);
        manager.add(ticket1);
        manager.add(ticket2);
        manager.add(ticket3);
        manager.add(ticket4);
        manager.add(ticket5);
        manager.add(ticket6);
        manager.add(ticket7);
        manager.add(ticket8);
        Comparator<Ticket> comparator = new TicketTimeComparator();

        Ticket[] actual = manager.searchAndSortBy("MSK", "ND", comparator);
        Ticket[] expected = {};

        Assertions.assertArrayEquals(expected, actual);
    }
    @Test
    public void testSortOneTicketsNew() {
        AviaSouls manager = new AviaSouls();
        Ticket ticket1 = new Ticket("MSK", "RND", 5000, 11, 13);
        Ticket ticket2 = new Ticket("MSK", "RND", 6000, 15, 17);
        Ticket ticket3 = new Ticket("MSK", "RND", 17000, 10, 12);
        Ticket ticket4 = new Ticket("MSK", "RND", 2000, 14, 16);
        Ticket ticket5 = new Ticket("SPB", "RND", 3000, 9, 11);
        Ticket ticket6 = new Ticket("RND", "NSK", 15000, 11, 15);
        Ticket ticket7 = new Ticket("MSK", "RND", 10000, 20, 23);
        Ticket ticket8 = new Ticket("SPB", "MSK", 2000, 8, 10);
        manager.add(ticket1);
        manager.add(ticket2);
        manager.add(ticket3);
        manager.add(ticket4);
        manager.add(ticket5);
        manager.add(ticket6);
        manager.add(ticket7);
        manager.add(ticket8);
        Comparator<Ticket> comparator = new TicketTimeComparator();

        Ticket[] actual = manager.searchAndSortBy("SPB", "MSK", comparator);
        Ticket[] expected = {ticket8};

        Assertions.assertArrayEquals(expected, actual);
    }

}

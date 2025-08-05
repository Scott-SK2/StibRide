/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author nadou
 */
public class BubbleSortTest {
    
    public BubbleSortTest() {
    }

    @Test
public void whenSortedWithBubbleSort_thenGetSortedArray() {
    int[] array = { 2, 1, 4, 6, 3, 5 };
    int[] sortedArray = { 1, 2, 3, 4, 5, 6 };
    BubbleSort bubbleSort = new BubbleSort(array,6);
   
    
    assertArrayEquals(bubbleSort.getArr(), sortedArray);
}
    
}

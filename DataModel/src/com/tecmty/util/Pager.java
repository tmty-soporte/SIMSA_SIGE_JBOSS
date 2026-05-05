package com.tecmty.util;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;


public class Pager {
    private static final String[] PAGE_SIZES = { "25", "50", "100", "500" };
    private static final String[] PAGE_SIZES_12LECTURES = 
    { "12", "24", "60", "120" };
    private static final String S_RET = "success";

    private static int RANGE_SIZE = 2;
    private int rangeSize;
    private int pageSize;
    private int numRows;
    private int numPages;
    private int crntPage;
    private int iRow;
    private int fRow;
    private boolean next = false;
    private boolean prev = false;
    private List pages;
    private String sRet;

    public Pager(int pageSize, List pages) {
        this(pageSize, RANGE_SIZE, pages);
    }

    public Pager(int pageSize, int rangeSize, List pages) {
        this(pageSize, rangeSize, pages, S_RET);
    }

    public Pager(int pageSize, int rangeSize, List pages, String sRet) {
        this.rangeSize = rangeSize;
        this.pages = pages;
        this.numRows = pages.size();
        this.sRet = sRet;
        setPageSize(pageSize);
    }

    public void setPager(List pages) {
        this.pages = pages;
        if (pages != null)
            this.numRows = pages.size();
        else
            this.numRows = 0;
        goFirst();
    }

    public void setPageSize(int pageSize) {
        this.pageSize = pageSize;
        numPages = numRows / pageSize;
        if (numRows > numPages * pageSize)
            numPages++;
        goFirst();
    }

    private void setPager() {
        iRow = (crntPage - 1) * pageSize;
        fRow = crntPage * pageSize;
        if (numRows < fRow)
            fRow = numRows;
        prev = crntPage > 1;
        next = crntPage < numPages;
    }

    public void setSRet(String sRet) {
        this.sRet = sRet;
    }

    public void goFirst() {
        goPage(1);
    }

    public void goLast() {
        goPage(numPages);
    }

    public void goPage(int pageIdx) {
        if (0 <= pageIdx && pageIdx <= numPages) {
            crntPage = pageIdx;
            setPager();
        }
    }

    public void goNext() {
        if (next) {
            crntPage++;
            setPager();
        }
    }

    public void goPrev() {
        if (prev) {
            crntPage--;
            setPager();
        }
    }

    public boolean hasNext() {
        return next;
    }

    public boolean hasPrev() {
        return prev;
    }

    public boolean isFirst() {
        return crntPage == 1;
    }

    public boolean isLast() {
        return crntPage == numPages;
    }

    public int getIRange() {
        return crntPage - rangeSize < 1 ? 1 : crntPage - rangeSize;
    }

    public int getFRange() {
        return crntPage + rangeSize > numPages ? numPages : 
               crntPage + rangeSize;
    }

    public int getNumPages() {
        return numPages;
    }

    public int getPageSize() {
        return pageSize;
    }

    public int getCurrentPage() {
        return crntPage;
    }

    public List getPage() {
        return new ArrayList(pages.subList(iRow, fRow));
    }

    public static List getPageSizes() {
        return new ArrayList(Arrays.asList(PAGE_SIZES));
    }

    public static List getPageSizesLectures() {
        return new ArrayList(Arrays.asList(PAGE_SIZES_12LECTURES));
    }

    public String getSRet() {
        return sRet;
    }

    public static void main(String[] args) {
        Pager pager = new Pager(7, getRegs(498));
        System.out.println("pager con " + pager.getNumPages() + " paginas");
        System.out.println("paginas con " + pager.getPageSize() + 
                           " registros");
        System.out.println("pagina actual: " + pager.getCurrentPage());
        List l = pager.getPage();
        System.out.print("datos: ");
        for (Iterator i = l.iterator(); i.hasNext(); )
            System.out.print(i.next() + " ");
        System.out.println();
        while (pager.hasNext()) {
            pager.goNext();
            System.out.println("pagina actual: " + pager.getCurrentPage());
            l = pager.getPage();
            System.out.print("datos: ");
            for (Iterator i = l.iterator(); i.hasNext(); )
                System.out.print(i.next() + " ");
            System.out.println();
        }
        System.out.println("pagina actual: " + pager.getCurrentPage());
        l = pager.getPage();
        System.out.print("datos: ");
        for (Iterator i = l.iterator(); i.hasNext(); )
            System.out.print(i.next() + " ");
        System.out.println();
        while (pager.hasPrev()) {
            pager.goPrev();
            System.out.println("pagina actual: " + pager.getCurrentPage());
            l = pager.getPage();
            System.out.print("datos: ");
            for (Iterator i = l.iterator(); i.hasNext(); )
                System.out.print(i.next() + " ");
            System.out.println();
        }

        System.out.println("ahora de 13 en 13 ");
        pager.setPageSize(13);

        System.out.println("pager con " + pager.getNumPages() + " paginas");
        System.out.println("paginas con " + pager.getPageSize() + 
                           " registros");
        System.out.println("pagina actual: " + pager.getCurrentPage());
        l = pager.getPage();
        System.out.print("datos: ");
        for (Iterator i = l.iterator(); i.hasNext(); )
            System.out.print(i.next() + " ");
        System.out.println();
        while (pager.hasNext()) {
            pager.goNext();
            System.out.println("pagina actual: " + pager.getCurrentPage());
            l = pager.getPage();
            System.out.print("datos: ");
            for (Iterator i = l.iterator(); i.hasNext(); )
                System.out.print(i.next() + " ");
            System.out.println();
        }
        System.out.println("pagina actual: " + pager.getCurrentPage());
        l = pager.getPage();
        System.out.print("datos: ");
        for (Iterator i = l.iterator(); i.hasNext(); )
            System.out.print(i.next() + " ");
        System.out.println();
        while (pager.hasPrev()) {
            pager.goPrev();
            System.out.println("pagina actual: " + pager.getCurrentPage());
            l = pager.getPage();
            System.out.print("datos: ");
            for (Iterator i = l.iterator(); i.hasNext(); )
                System.out.print(i.next() + " ");
            System.out.println();
        }
        System.out.println("salta hasta la ultima pagina");
        pager.goLast();
        System.out.println("pagina actual: " + pager.getCurrentPage());
        l = pager.getPage();
        System.out.print("datos: ");
        for (Iterator i = l.iterator(); i.hasNext(); )
            System.out.print(i.next() + " ");
        System.out.println();
        System.out.println("salta a la pagina de en medio");
        pager.goPage(pager.getCurrentPage() / 2);
        System.out.println("pagina actual: " + pager.getCurrentPage());
        l = pager.getPage();
        System.out.print("datos: ");
        for (Iterator i = l.iterator(); i.hasNext(); )
            System.out.print(i.next() + " ");
        System.out.println();
    }

    private static List getRegs(int size) {
        ArrayList lTmp = new ArrayList(size);
        for (int i = 0; i < size; i++)
            lTmp.add("L" + i);
        return lTmp;
    }

}

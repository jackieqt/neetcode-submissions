class Page {
    String url;
    Page prev;
    Page next;

    Page(String url) {
        this.url = url;
        this.prev = null;
        this.next = null;
    }
}

class BrowserHistory {

    Page head;
    Page tail;
    Page current;

    public BrowserHistory(String homepage) {
        Page newPage = new Page(homepage);

        head = newPage;
        tail = newPage;
        current = newPage;
    }
    
    public void visit(String url) {
        Page newPage = new Page(url);

        current.next = newPage;
        newPage.prev = current;
        current = current.next;

        if (current.next == null) {
            tail = current;
        }

    }
    
    public String back(int steps) {
        int i = 0;

        Page newCurrent = current;

        while (i < steps && newCurrent.prev != null) {
            newCurrent = newCurrent.prev;
            i++;
        }

        current = newCurrent;
        return current.url;
    }
    
    public String forward(int steps) {
        int i = 0;

        Page newCurrent = current;

        while (i < steps && newCurrent.next != null) {
            newCurrent = newCurrent.next;
            i++;
        }

        current = newCurrent;
        return current.url;
    }
}

class OrderedStream {
    String[] str;
    int ptr;
    public OrderedStream(int n) {
        this.str=new String[n];
        this.ptr=0;
    }
    public List<String> insert(int idKey, String value) {
        str[idKey-1]=value;
        List<String>res=new ArrayList<>();
        while(ptr<str.length&&str[ptr]!=null){
            res.add(str[ptr]);
            ptr++;
        }
        return res;
    }
}

/**
 * Your OrderedStream object will be instantiated and called as such:
 * OrderedStream obj = new OrderedStream(n);
 * List<String> param_1 = obj.insert(idKey,value);
 */
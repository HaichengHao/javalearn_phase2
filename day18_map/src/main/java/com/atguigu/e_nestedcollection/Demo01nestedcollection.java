package com.atguigu.e_nestedcollection;

import org.junit.Test;

import java.util.*;

/*
集合嵌套
 */
public class Demo01nestedcollection {
    @Test
    public void list(){
        ArrayList<String> list1 = new ArrayList<>();
        list1.add("张三");
        list1.add("李四");


        ArrayList<String> list2 = new ArrayList<>();
        list2.add("王五");
        list2.add("赵六");


        ArrayList<ArrayList<String>> list = new ArrayList<>();
        list.add(list1);
        list.add(list2);

        System.out.println(list);

        for (ArrayList<String> arrlst : list) {
            for (String s : arrlst) {
                System.out.println(s);
            }
        }
        /*
        [[张三, 李四], [王五, 赵六]]
        张三
        李四
        王五
        赵六
         */

    }


    @Test
    public void listInMap(){
        HashMap<Integer, String> map1 = new HashMap<>();
        map1.put(1,"张三");
        map1.put(2,"李四");
        HashMap<Integer,String> map2 = new HashMap<>();
        map2.put(3,"王五");
        map2.put(4,"赵六");

        ArrayList<HashMap<Integer, String>> hashMaps = new ArrayList<>();
        hashMaps.add(map1);
        hashMaps.add(map2);
//        System.out.println(hashMaps);
        //[{1=张三, 2=李四}, {3=王五, 4=赵六}]


        for (HashMap<Integer, String> hashMap : hashMaps) {
            Set<Map.Entry<Integer,String>> set = hashMap.entrySet();
            System.out.println(hashMap.entrySet());
            for (Map.Entry<Integer, String> entry : set) {
                System.out.println(entry.getKey()+"="+entry.getValue());
            }

        }
        /*
            [1=张三, 2=李四]
            1=张三
            2=李四
            [3=王五, 4=赵六]
            3=王五
            4=赵六
         */

    }
}

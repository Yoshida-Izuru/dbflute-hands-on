package org.docksidestage.handson.exercise;

import javax.annotation.Resource;

import static org.junit.Assert.assertTrue;
import org.junit.Test;

import org.docksidestage.handson.dbflute.exbhv.MemberBhv;
import org.docksidestage.handson.unit.UnitContainerTestCase;

public class HandsOn02Test extends UnitContainerTestCase {

    @Resource
    private MemberBhv memberBhv;

    @Test
    public void test_existsTestData() {
        // ## Arrange ##

        // ## Act ##
        int count = memberBhv.selectCount(cb -> {
        });
        // ## Assert ##
        assertTrue(count > 0);
    }

}

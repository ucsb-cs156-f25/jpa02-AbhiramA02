package edu.ucsb.cs156.spring.hello;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TeamTest {

    Team team;

    @BeforeEach
    public void setup() {
        team = new Team("test-team");    
    }

    @Test
    public void getName_returns_correct_name() {
       assert(team.getName().equals("test-team"));
    }

   
    // TODO: Add additional tests as needed to get to 100% jacoco line coverage, and
    // 100% mutation coverage (all mutants timed out or killed)
    @Test
    public void toString_returns_correct_string(){
        assertEquals("Team(name=test-team, members=[])", team.toString());
    }

    @Test
    void equals_same_reference_true() {
        Team t = new Team("A");
        assertTrue(t.equals(t));
    }

    @Test
    void equals_different_type_false() {
        Team t = new Team("A");
        assertFalse(t.equals("not-a-team"));
    }

    @Test
    void equals_same_name_same_members_true() {
        Team t1 = new Team("A");
        Team t2 = new Team("A");

        t1.addMember("Alice");
        t1.addMember("Bob");
        t2.addMember("Alice");
        t2.addMember("Bob");

        assertTrue(t1.equals(t2));
        assertTrue(t2.equals(t1)); 
    }

    @Test
    void equals_same_name_different_members_false() {
        Team t1 = new Team("A");
        Team t2 = new Team("A");

        t1.addMember("Alice");
        t1.addMember("Bob");
        t2.addMember("Alice"); 

        assertFalse(t1.equals(t2));
        assertFalse(t2.equals(t1)); 
    }

    @Test
    void equals_different_name_same_members_false() {
        Team t1 = new Team("A");
        Team t2 = new Team("B");

        t1.addMember("Alice");
        t2.addMember("Alice");

        assertFalse(t1.equals(t2));
        assertFalse(t2.equals(t1));
    }

    @Test
    void hashCode_equalObjects_equalHash() {
        Team t1 = new Team("foo");
        t1.addMember("bar");
        Team t2 = new Team("foo");
        t2.addMember("bar");
        assertEquals(t1.hashCode(), t2.hashCode());
    }

    @Test
    void hashCode_known_value_for_simple_team() {
        Team t = new Team("test-team");
        int EXPECTED = -1226298695;
        assertEquals(EXPECTED, t.hashCode());
    }
}

package model.database;

import java.util.ArrayList;

import model.member.Member;

public interface MemberDataSource {
  public ArrayList<Member> loadMembers ();
}

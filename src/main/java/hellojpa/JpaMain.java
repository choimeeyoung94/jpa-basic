package hellojpa;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence. Persistence;
import java.util.List;

public class JpaMain {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence. createEntityManagerFactory("hello");
        EntityManager em = emf. createEntityManager();
        EntityTransaction tx = em.getTransaction();

        tx.begin();

        try {
            // 1. Member 저장
            System.out.println("=== Member 저장 시작 ===");
            Member member = new Member();
            member.setId(1L);
            member. setName("helloA");
            em.persist(member);
            System.out.println("=== Member 저장 완료 ===");

            // 2. Member 조회
            System.out.println("\n=== Member 조회 시작 ===");
            //Member findMember = em.find(Member.class, 1L);
            List<Member> result = em.createQuery("select m from Member as m", Member.class).getResultList();

            // 3. member 수정
            result.get(0).setName("helloJPA");

            if ( result.get(0) != null) {
                System.out. println("findMember.id = " +  result.get(0).getId());
                System.out.println("findMember.name = " +  result.get(0).getName());
            } else {
                System.out. println("Member를 찾을 수 없습니다.");
            }

            System.out.println("\n=== 트랜잭션 커밋 시작 ===");
            tx.commit();
            System.out.println("=== 트랜잭션 커밋 완료 ===");

        } catch (Exception e) {
            System.out.println("=== 에러 발생!  ===");
            tx.rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }

        emf.close();
        System.out.println("=== 프로그램 종료 ===");
    }
}
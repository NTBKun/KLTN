public class KLTN <T,V> implements Comparable<KLTN<T, V>>{
    private T student;
    private V advisor;
    private String topicName;

    public KLTN(T student, V advisor, String topicName) {
        this.student = student;
        this.advisor = advisor;
        this.topicName = topicName;
    }

    public String getTopicName() {
        return topicName;
    }
    public void setTopicName(String topicName) {
        this.topicName = topicName;
    }

    public T getStudent() {
        return student;
    }

    public void setStudent(T student) {
        this.student = student;
    }

    public V getAdvisor() {
        return advisor;
    }

    public void setAdvisor(V advisor) {
        this.advisor = advisor;
    }

    @Override
    public int compareTo(KLTN<T,V> o) {
        return this.topicName.compareTo(o.getTopicName());
    }

    public String toString() {
        return "KLTN{" + "topic=" + topicName + ", student=" + student + ", advisor=" + advisor + '}';
    }
}

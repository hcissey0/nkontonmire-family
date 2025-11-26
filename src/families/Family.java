package families;

/**
 * The type Family.
 */
public class Family {
    private String name;
    private String father;
    private String mother;
    private String son;
    private String daughter;
    private String grandmother;

    /**
     * Instantiates a new Family.
     *
     * @param name        the name
     * @param father      the father
     * @param mother      the mother
     * @param son         the son
     * @param daughter    the daughter
     * @param grandmother the grandmother
     */
    public Family(String name, String father,
                  String mother, String son,
                  String daughter, String grandmother) {
        this.name = name;
        this.father = father;
        this.mother = mother;
        this.son = son;
        this.daughter = daughter;
        this.grandmother = grandmother;
    }

    /**
     * Gets mother.
     *
     * @return the mother
     */
    public String getMother() {
        return mother;
    }

    /**
     * Sets mother.
     *
     * @param mother the mother
     */
    public void setMother(String mother) {
        this.mother = mother;
    }

    /**
     * Gets son.
     *
     * @return the son
     */
    public String getSon() {
        return son;
    }

    /**
     * Sets son.
     *
     * @param son the son
     */
    public void setSon(String son) {
        this.son = son;
    }

    /**
     * Gets father.
     *
     * @return the father
     */
    public String getFather() {
        return father;
    }

    /**
     * Sets father.
     *
     * @param father the father
     */
    public void setFather(String father) {
        this.father = father;
    }

    /**
     * Gets daughter.
     *
     * @return the daughter
     */
    public String getDaughter() {
        return daughter;
    }

    /**
     * Sets daughter.
     *
     * @param daughter the daughter
     */
    public void setDaughter(String daughter) {
        this.daughter = daughter;
    }

    /**
     * Gets grandmother.
     *
     * @return the grandmother
     */
    public String getGrandmother() {
        return grandmother;
    }

    /**
     * Sets grandmother.
     *
     * @param grandmother the grandmother
     */
    public void setGrandmother(String grandmother) {
        this.grandmother = grandmother;
    }



    /**
     * Gets name.
     *
     * @return the name
     */
    public String getName() {
        return name;
    }

    /**
     * Sets name.
     *
     * @param name the name
     */
    public void setName(String name) {
        this.name = name;
    }
}

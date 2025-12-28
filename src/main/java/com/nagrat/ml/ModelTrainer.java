package com.nagrat.ml;

import java.util.Random;

import weka.classifiers.Evaluation;
import weka.classifiers.trees.J48;
import weka.core.Instances;
import weka.core.converters.ConverterUtils.DataSource;

public class ModelTrainer {
    public static void main(String[] args) throws Exception {
        // load arff
        DataSource source = new DataSource("src/main/resources/fitness_activities.arff");
        Instances dataset = source.getDataSet();

        dataset.setClassIndex(dataset.numAttributes() - 1);
        // kept returning an error in which notes is string...
        // so remove it from this instance
        dataset.deleteAttributeAt(dataset.attribute("notes").index());
        // set seed to my SID for re-producability
        dataset.randomize(new Random(12169388));

        int trainSize = (int) Math.round(dataset.numInstances() * 0.7);
        int testSize = dataset.numInstances() - trainSize;

        Instances train = new Instances(dataset, 0, trainSize);
        Instances test = new Instances(dataset, trainSize, testSize);

        J48 tree = new J48();
        tree.buildClassifier(train);

        Evaluation eval = new Evaluation(train);
        eval.evaluateModel(tree, test);

        System.out.println(eval.toSummaryString());
        System.out.println(eval.toClassDetailsString());
        System.out.println(eval.toMatrixString());
        // // write model from arff
        // weka.core.SerializationHelper.write("src/main/resources/fitness_model.model", tree);
        // System.out.println("Done");
    }
}

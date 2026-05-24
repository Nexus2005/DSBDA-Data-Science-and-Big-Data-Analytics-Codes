# 📊 Data Science & Big Data Analytics (DSBDA) Practicals

[![Python](https://img.shields.io/badge/Python-3.8%20%7C%203.9%20%7C%203.10-blue.svg)](https://www.python.org/)
[![Jupyter](https://img.shields.io/badge/Jupyter-Notebook-orange.svg)](https://jupyter.org/)
[![Hadoop](https://img.shields.io/badge/Apache-Hadoop-yellow.svg)](https://hadoop.apache.org/)
[![Spark](https://img.shields.io/badge/Apache-Spark-red.svg)](https://spark.apache.org/)

This repository contains the complete practical codes, datasets, reports, and mini-projects for the **Data Science and Big Data Analytics (DSBDA)** course, part of the Third Year (T.E.) Computer Engineering curriculum under **Savitribai Phule Pune University (SPPU)**.

---

## 📚 Course Modules & Practicals

### 📈 Group A: Data Science & Analytics (Python & Jupyter)

1. **Data Wrangling I**: Data preprocessing on Employee & Student datasets. Handles null values, formatting, data types conversion, and normalization using `pandas`.
2. **Data Wrangling II**: Data analytics on Academic Performance. Uses box plots, scatter plots, and mathematical bounds to detect and handle outliers.
3. **Descriptive Statistics**: Calculates measures of central tendency (mean, median, mode) and variability (standard deviation, variance, range) using custom datasets.
4. **Data Analytics I (Regression)**: Implements Linear Regression models to predict house pricing (Boston Housing dataset) and salary predictions.
5. **Data Analytics II (Classification)**: Implements Logistic Regression models for classifying users on Social Network Ads.
6. **Data Analytics III (Naive Bayes)**: Implements a Naive Bayes Classifier on the Iris Flower dataset to predict flower species.
7. **Text Analytics**: Natural Language Processing (NLP) tasks including tokenization, POS tagging, stopword removal, stemming, and lemmatization using `nltk`.
8. **Data Visualization I**: Visualizing age/income distributions using histograms.
9. **Data Visualization II**: Visualizing student marks and academic distributions using box plots.
10. **Data Visualization III**: Advanced multi-variable visualizations on the Iris dataset (pairs plot, distribution curves).

---

### 🐘 Group B: Big Data Frameworks (Hadoop MapReduce & Apache Spark)

Located in `Syllabus/Group B/`:
- **WordCount.java**: Standard Hadoop MapReduce Java implementation to count word occurrences in input text files.
- **WeatherAverage.java**: MapReduce job to calculate average temperatures and weather parameters over yearly logs.
- **LogProcessor.php/Java**: Custom log scanner to identify patterns, errors, and access frequencies in system log dumps.
- **SparkWordCount.scala**: Fast, in-memory word count utility written using Apache Spark and Scala.

---

## 🚀 Mini Projects

Located in the `Mini Project/` directory:

1. **💉 Covid Vaccine Mini Project** (`Covid Vaccine Mini Project.ipynb`)
   - Detailed analysis of global COVID-19 vaccination distribution datasets.
   - Evaluates progress, daily vaccination rates, manufacturers, and geographic distributions.
   - Includes detailed reports and data visualization trends.

2. **🎬 Movie Recommendation Mini Project** (`Movie Recommendation Mini Project.ipynb`)
   - Collaborative and content-based filtering algorithms.
   - Recommends movies to users based on historical viewing profiles, rating behaviors, and genre preferences.

---

## 📁 Repository Directory Structure

```text
DSBDA-Data-Science-and-Big-Data-Analytics-Codes/
│
├── .gitignore                     # Git ignore rules for checkpoints and virtualenvs
├── README.md                      # Project documentation (this file)
│
├── Mini Project/                  # Mini project source code and zips
│   ├── Covid Vaccine Mini Project.ipynb
│   ├── Movie Recommendation Mini Project.ipynb
│   ├── Mini_Project_Report (2).zip
│   └── Mini_Project_Report (3).zip
│
├── Syllabus/                      # Course practical guidelines & templates
│   ├── Group B/                   # Big data map-reduce exercises
│   │   ├── LogProcessor.java      # Java log processing script
│   │   ├── SparkWordCount.scala   # Scala Spark execution script
│   │   ├── WeatherAverage.java    # Java temperature averaging MapReduce
│   │   └── WordCount.java         # Java classic MapReduce WordCount
│   └── *.ipynb                    # Base assignment outlines
│
└── *.ipynb                        # Practical files containing complete runs
```

---

## 🛠️ Step-by-Step Installation & Setup

To run these codes locally on your machine, follow these instructions:

### 1. Clone the Repository
Clone the repository or download the ZIP file:
```bash
git clone https://github.com/Nexus2005/DSBDA-Data-Science-and-Big-Data-Analytics-Codes.git
cd DSBDA-Data-Science-and-Big-Data-Analytics-Codes
```

### 2. Install Python Environment
Ensure you have Python (version 3.8 to 3.10 is recommended) installed. You can check your version with:
```bash
python --version
```

### 3. Install Python Libraries
Install the necessary data science libraries using `pip`:
```bash
pip install pandas numpy matplotlib seaborn scikit-learn nltk jupyter
```

### 4. Run Jupyter Notebook
Launch the Jupyter Notebook server:
```bash
jupyter notebook
```
This opens the Jupyter control panel in your default browser. Click on any `.ipynb` file to run the cells.

### 5. Running Big Data Assignments (Group B)
To run Hadoop MapReduce files:
1. Ensure Java JDK 8/11 and Apache Hadoop are installed and configured in your environment variable paths.
2. Compile the Java files:
   ```bash
   javac -classpath `hadoop classpath` -d wordcount_classes WordCount.java
   jar -cvf wordcount.jar -C wordcount_classes/ .
   ```
3. Run the MapReduce job:
   ```bash
   hadoop jar wordcount.jar WordCount /input_dir /output_dir
   ```
For Apache Spark (Scala):
- Use `spark-shell` or run via `spark-submit`.

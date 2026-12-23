# Psychometric Structure and Latent Profiles on Personality Questionnaire Data

A two-part statistics/data-science project analyzing IPIP Big Five (OCEAN) personality questionnaire data from about 1 million respondents. Part 1 recovers the underlying five-factor psychometric structure with Exploratory Factor Analysis (R / Quarto). Part 2 uses the resulting factor scores to identify latent personality profiles with Gaussian Mixture Models and other clustering methods (Python / Jupyter).

**Authors:** Sadki, Jarmoszko, Hossain, Ferchichi, de La Ville Bauge, Forest

## Repository contents

```
SubjectClusteringBig5_..._Forest.qmd    # Part 1: Exploratory Factor Analysis (R, Quarto document)
SubjectClusteringBig5_..._Forest.pdf    # Rendered report for Part 1
SubjectClusteringBig5_..._Forest.ipynb  # Part 2: Latent profile modelling and clustering (Python notebook)
```

## Data

The dataset is the IPIP 50-item Big Five personality test, available on Kaggle: [Big Five Personality Test](https://www.kaggle.com/datasets/tunguz/big-five-personality-test). It contains 10 items for each of the five traits (Extraversion, Neuroticism, Agreeableness, Conscientiousness, Openness), rated on a 1 to 5 Likert scale. The raw file has 1,015,341 responses; after removing duplicate submissions and rows with missing data, 696,845 responses remain for analysis.

## Part 1: Exploratory Factor Analysis (R / Quarto)

Goal: recover the Big Five latent structure directly from the 50 individual questionnaire items.

1. **Data cleaning**: keep unique submissions only, drop rows with missing values.
2. **Correlation structure**: compute a polychoric correlation matrix on the ordinal item responses (cached to disk, since the computation is expensive on this many rows).
3. **How many factors to extract**: assessed with Velicer's MAP criterion and the Very Simple Structure (VSS) criterion.
4. **Method comparisons**, each benchmarked against the main analysis:
   - Extraction method: ULS/minres vs. Maximum Likelihood (ML).
   - Rotation: Varimax (orthogonal) vs. Oblimin (oblique).
   - Correlation input: Pearson vs. polychoric correlation matrix.
5. **Validation**: inter-factor correlations from the oblique rotation are compared against the meta-analytic correlations reported by Van der Linden et al. (2010); loading heatmaps and per-method histograms are used throughout to visualize agreement between approaches.
6. **Interactive quiz**: a chunk that lets you answer the 50 IPIP items yourself in the R console and returns your own Big Five factor scores and percentile ranking against the sample.

## Part 2: Latent Profile Modelling and Clustering (Python / Jupyter)

Built on top of the five factor scores produced in Part 1.

1. **Phase 1, data import**: load the pre-computed factor scores.
2. **Phase 2, latent profile modelling**: fit Gaussian Mixture Models for 2 to 10 components and select the number of profiles using AIC/BIC.
3. **Phase 3, final model**: fit the retained model (K = 4), then extract each profile's demographic share and psychological signature (visualized as a radar chart).
4. **Phase 3b, cluster validation**: kernel density estimation to check whether the clusters reflect real structure rather than random fluctuation.
5. **Phase 4, individual assignment**: assign each respondent to their most likely profile and enrich the dataset with this label.
6. **Phase 4b, soft clustering**: compute a profile purity/confidence score per respondent and restrict some comparisons to "pure" respondents (over 75% certainty).
7. **Phase 5, comparison visualization**: a grouped bar chart contrasting the trait-by-trait signature of each profile.
8. **Robustness check**: an alternative clustering comparison (Mean Shift, with bandwidth chosen via a quantile heuristic, and K-Means, evaluated with the Elbow method and the Calinski-Harabasz index) to see whether the same latent structure emerges under different clustering approaches.
9. **Closing extension**: a Mixture of Factor Analyzers (MFA) approach for a more rigorous statistical read on the differences between clusters.

Note: most of the notebook is written in English, but the markdown commentary in the clustering-comparison section (Mean Shift / K-Means) is written in French.

## Requirements

- **R** (Quarto): `psych`, `ggplot2`, `pheatmap`, `tidyr`, `dplyr`, `gridExtra`
- **Python**: `numpy`, `pandas`, `matplotlib`, `seaborn`, `factor_analyzer`, `scikit-learn`

## Usage

1. Download the dataset from Kaggle and place it where the Quarto document expects it (see the "Data Cleaning" section of the `.qmd` file).
2. Render the `.qmd` file to run the factor analysis; this produces the factor scores file consumed by Part 2.
3. Run the notebook to reproduce the clustering and latent-profile analysis on those factor scores.

The pre-rendered PDF report contains the full output of Part 1 for quick reference without re-running the code.
